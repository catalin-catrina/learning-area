package dev.leo.sandbox.streams;

import java.util.List;

record Song(String title, int seconds) {
}

public class SongStreamDemo {
    public static void main(String[] args) {
        List<Song> songs = List.of(
                new Song("Short one", 90),
                new Song("Long one", 400),
                new Song("Longer one", 700));

        List<String> longTitles = songs.stream()
                .filter(s -> {
                    System.out.println("filter: " + s.title());
                    return s.seconds() > 300;
                })
                .map(s -> {
                    System.out.println("map: " + s.title());
                    return s.title();
                })
                .toList();

        System.out.println(longTitles);

        System.out.println("--- part 2 ---");
        songs.stream().filter(s -> {
            System.out.println("checking: " + s.title());
            return s.seconds() > 300;
        });
        System.out.println("done");
    }
}