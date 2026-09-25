package com.keysheet.demo.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class MusicTheoryService {

    private static final List<String> CHROMATIC_SHARPS = List.of(
            "C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B"
    );
    private static final Map<String,String> FLAT_TO_SHARP = Map.of(
            "Db", "C#",
            "Eb", "D#",
            "Gb", "F#",
            "Ab", "G#",
            "Bb", "A#"
    );

    private static final Pattern CHORD_PRO_PATTERN = Pattern.compile("\\[([^\\]]+)\\]");

    public String transposeLyricsAndChordsToKey(String text, String fromKey, String toKey) {
        int semitones = calculateSemitoneDistance(fromKey, toKey);
        return transposeLyricsAndChords(text, semitones);
    }

    public String transposeLyricsAndChords(String text, int semitones){
        if (text == null || text.isBlank() || semitones==0){
            return text;
        }

        Matcher matcher = CHORD_PRO_PATTERN.matcher(text);
        StringBuilder result = new StringBuilder();

        while (matcher.find())
        {
            String chord= matcher.group(1);
            String transposedChord = transposeChord(chord,semitones);
            matcher.appendReplacement(result,Matcher.quoteReplacement("[" + transposedChord + "]"));
        }
        matcher.appendTail(result);
        return result.toString();
    }

    public String transposeChord(String chord, int semitones) {
        if (chord==null || semitones==0 || chord.isBlank()){
            return chord;
        }

        chord=chord.trim();

        if (chord.contains("/")){
            String[] parts = chord.split("/");
            String transposedFirstChord = transposeSingleChord(parts[0],semitones);
            String transposedSecondChord = transposeSingleChord(parts[1],semitones);
            return transposedFirstChord+"/"+transposedSecondChord;
        }

        return transposeSingleChord(chord,semitones);
    }

    public String transposeSingleChord(String Chordpart, int semitones) {
        String rootNote = extractRootNote(Chordpart);
        if (rootNote.isEmpty()){
            return Chordpart;
        }

        String suffix=Chordpart.substring(rootNote.length());
        int noteIndex = getNodeIndex(rootNote);
        if (noteIndex==-1){
            return Chordpart;
        }

        int newIndex = ((noteIndex+semitones)%12+12)%12;
        String newRootNote = CHROMATIC_SHARPS.get(newIndex);

        return newRootNote+suffix;
    }

    public int getNodeIndex(String note) {
        if(note==null || note.isEmpty()){
            return -1;
        }

        //Normalizing flats(b)
        String formattedNote=Character.toUpperCase(note.charAt(0))+(note.length()>1?note.substring(1):"");

        if (FLAT_TO_SHARP.containsKey(formattedNote)) {
            formattedNote=FLAT_TO_SHARP.get(formattedNote);
        }

        return CHROMATIC_SHARPS.indexOf(formattedNote);
    }

    public String extractRootNote(String chord) {
        if(chord==null || chord.isBlank()){
            return "";
        }

        //2-Character Chords
        if(chord.length()>=2){
            if (chord.charAt(1)=='#' || chord.charAt(1)=='b'){
                return chord.substring(0,2);
            }
        }

        //1-Character Chord
        char firstChar=Character.toUpperCase(chord.charAt(0));
        if (firstChar >= 'A' && firstChar <= 'G'){
            return String.valueOf(firstChar);
        }

        return "";
    }

    public int calculateSemitoneDistance(String fromKey, String toKey){
        if (fromKey==null || toKey ==null){
            return 0;
        }

        String normalizedFrom = extractRootNote(fromKey.trim());
        String normalizedTo = extractRootNote(toKey.trim());

        int fromIndex = getNodeIndex(normalizedFrom);
        int toIndex = getNodeIndex(normalizedTo);

        if (fromIndex<0 || toIndex <0){
            return 0;
        }

        return (toIndex - fromIndex+12)%12;

    }

}
