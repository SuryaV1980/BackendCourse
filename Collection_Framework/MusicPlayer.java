package com.java.Assignment3;

import java.util.LinkedList;

public class MusicPlayer {

    public static void main(String[] args) {
        // LinkedList implements both List and Deque:
        // O(1) addFirst / removeLast and bidirectional navigation via ListIterator

    	        LinkedList<String> songs = new LinkedList<>();

    	        songs.add("Song A");
    	        songs.add("Song B");
    	        songs.add("Song C");

    	        songs.addFirst("Song Intro");
    	        songs.removeLast();

    	        System.out.println(songs);
    }
}
// Q2. Scenario: Music player where users add songs at the beginning,
// remove songs from the end, and navigate through songs.
// Collection: LinkedList (java.util.LinkedList)
