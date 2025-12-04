# Podcast Library (Java Console)

## Purpose

A small Java console application to manage a local library of podcasts.  
It loads podcast data from a text file and lets you list, search, and sort podcasts using a simple menu.

## Features

- Load podcasts from a text file (one podcast per line)
- Show all podcasts in a formatted list
- Search podcasts by year
- Search podcasts by genre
- Search podcasts by host (optional)
- Count how many podcasts exist in a specific genre (optional)
- Sort podcasts by year (optional)

## Project Structure

- `Podcast.java` – simple data class that stores title, host, genre, duration, and year
- `PodcastLibrary.java` – manages the list of podcasts and provides search/sort methods
- `Main.java` – console menu, file loading, and user interaction
- `podcasts.txt` – example input file with podcast data (title;host;genre;duration;year)

## Requirements

- Java 8 or later
- A terminal/command prompt

## How to Compile

From the project directory:
