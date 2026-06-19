package week4;
class GameCharacter {

	String name;

	GameCharacter(String name) {
		this.name = name;
	}

	void attack() {
		System.out.println(name + " attacks!");
	}
}

class Warrior extends GameCharacter {

	Warrior(String name) {
		super(name);
	}

	@Override
	void attack() {
		System.out.println(name + " swings sword! Melee damage: 85");
	}
}

class Archer extends GameCharacter {

	int arrowCount;

	Archer(String name, int arrowCount) {
		super(name);
		this.arrowCount = arrowCount;
	}

	@Override
	void attack() {
		System.out.println(name + " shoots an arrow! Arrows left: " + arrowCount);
		arrowCount--;
	}
}

class Mage extends GameCharacter {

	int mana;

	Mage(String name, int mana) {
		super(name);
		this.mana = mana;
	}

	@Override
	void attack() {
		System.out.println(name + " casts a spell! Mana used: 30, Mana left: " + (mana - 30));
		mana -= 30;
	}
}

public class GameCharacters {

	public static void main(String[] args) {

		GameCharacter[] characters = {
			new Warrior("Thor"),
			new Archer("Hawk Eye", 20),
			new Mage("Hulk", 100)
		};

		for (GameCharacter c : characters) {
			c.attack();
		}
	}
}