package week4;

class Song {

	String title;
	String artist;

	Song(String title, String artist) {
		this.title = title;
		this.artist = artist;
	}

	void play() {
		System.out.println("Playing: " + title + " by " + artist);
	}
}

class PopSong extends Song {

	PopSong(String title, String artist) {
		super(title, artist);
	}

	@Override
	void play() {
		System.out.println("[Pop] Playing: " + title + " by " + artist + " - catchy beat dropping!");
	}
}

class RockSong extends Song {

	RockSong(String title, String artist) {
		super(title, artist);
	}

	@Override
	void play() {
		System.out.println("[Rock] Playing: " + title + " by " + artist + " - guitar riff intensifies!");
	}
}

class JazzSong extends Song {

	JazzSong(String title, String artist) {
		super(title, artist);
	}

	@Override
	void play() {
		System.out.println("[Jazz] Playing: " + title + " by " + artist + " - smooth saxophone flowing...");
	}
}

public class MusicApp {

	public static void main(String[] args) {

		Song[] playlist = {
			new PopSong("Badal Pari", "Mohit Lama"),
			new RockSong("Guras Fulyo", "Birazzzz"),
			new JazzSong("Jugad Jindagii", "Sami magar")
		};

		System.out.println("--- Playlist ---");
		for (Song s : playlist) {
			s.play();
		}
	}
}