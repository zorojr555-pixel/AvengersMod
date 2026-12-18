package com.yourname.avengers;

import java.util.*;

public class AvengersCompleteGame {

    // ===== GUI / HUD SYSTEM =====
    static class GUI {
        static void showHUD(String hero, int health, int energy, String power) {
            System.out.println("=================================");
            System.out.println(" HERO: " + hero);
            System.out.println(" HP: " + health + " | ENERGY: " + energy + "%");
            System.out.println(" POWER READY: " + power);
            System.out.println("=================================");
        }
        static void alert(String msg) {
            System.out.println("[ALERT] " + msg);
        }
    }

    // ===== BASE HERO =====
    static abstract class Hero {
        String name;
        int health = 100;
        int energy = 100;
        boolean flying = false;
        Hero(String name) { this.name = name; }
        abstract void primaryPower();
        abstract void ultimate();
        void takeDamage(int dmg) {
            health -= dmg;
            System.out.println(name + " took " + dmg + " damage. HP: " + health);
            if (health <= 0) System.out.println(name + " is DOWN!");
        }
        void heal(int amount) {
            health = Math.min(100, health + amount);
            System.out.println(name + " healed to " + health);
        }
    }

    // ===== IRON MAN MARK 85 =====
    static class IronMan extends Hero {
        boolean nanotechSuit = true;
        IronMan() { super("Iron Man Mark 85"); }
        void fly() { flying = true; System.out.println("JARVIS: Thrusters at 100%. Flying like in Endgame!"); }
        void repulsor() { energy -= 10; System.out.println("PEW! Repulsor blast from palms!"); }
        void unibeam() { energy -= 40; System.out.println("UNIBEAM! Chest reactor mega blast!"); }
        void nanoShield() { System.out.println("Nanotech shield formed from suit!"); }
        void nanoBlade() { System.out.println("Nanotech blade formed on arm!"); }
        void missiles() { System.out.println("Shoulder micro-missiles launched: BOOM BOOM BOOM!"); }
        public void primaryPower() { repulsor(); }
        public void ultimate() {
            System.out.println("I AM IRON MAN.");
            System.out.println("*SNAP* Infinity Stones energy blast!");
            energy = 0;
        }
    }

    // ===== THOR =====
    static class Thor extends Hero {
        boolean worthy = true;
        Thor() { super("Thor Odinson"); }
        void throwMjolnir() { System.out.println("Mjolnir thrown! It returns to Thor's hand!"); }
        void lightning() { System.out.println("KRAKABOOM! Lightning from the sky!"); }
        void stormbreaker() { System.out.println("Stormbreaker axe summoned through Bifrost!"); }
        public void primaryPower() { if (worthy) throwMjolnir(); else System.out.println("You are not worthy!"); }
        public void ultimate() { System.out.println("BRING ME THANOS! God of Thunder mode, eyes glowing, mega lightning storm!"); }
    }

    // ===== CAPTAIN AMERICA =====
    static class CaptainAmerica extends Hero {
        CaptainAmerica() { super("Captain America"); }
        void shieldThrow() { System.out.println("Vibranium shield thrown! Bounces off 3 enemies and returns!"); }
        void shieldBlock() { System.out.println("Shield block! Bullets and lasers bounce off!"); }
        public void primaryPower() { shieldThrow(); }
        public void ultimate() { System.out.println("AVENGERS... ASSEMBLE! Cap lifts Mjolnir! Lightning shield combo!"); }
    }

    // ===== HULK =====
    static class Hulk extends Hero {
        int rage = 0;
        Hulk() { super("Hulk"); health = 300; }
        void smash() { rage += 20; System.out.println("HULK SMASH! Ground cracks, shockwave!"); }
        void superJump() { System.out.println("Hulk jumps over buildings!"); }
        void thunderClap() { System.out.println("THUNDER CLAP! Enemies fly back!"); }
        public void primaryPower() { smash(); }
        public void ultimate() { System.out.println("Puny god. Hulk grabs enemy and slams left-right-left-right!"); }
    }

    // ===== SPIDER-MAN =====
    static class SpiderMan extends Hero {
        SpiderMan() { super("Spider-Man Iron Spider"); }
        void webShoot() { System.out.println("THWIP! Web shot, enemy stuck to wall!"); }
        void webSwing() { System.out.println("Swinging between buildings!"); }
        void spiderSense() { System.out.println("Spider-Sense tingling! Dodge incoming attack!"); }
        void ironLegs() { System.out.println("Iron Spider mechanical legs deployed!"); }
        public void primaryPower() { webShoot(); }
        public void ultimate() { System.out.println("Instant Kill Mode activated by EDITH!"); }
    }

    // ===== BLACK PANTHER =====
    static class BlackPanther extends Hero {
        int kineticEnergy = 0;
        BlackPanther() { super("Black Panther"); }
        void absorb() { kineticEnergy += 30; System.out.println("Suit absorbed kinetic energy: " + kineticEnergy + "%"); }
        void release() { System.out.println("KINETIC BLAST! Purple shockwave released!"); kineticEnergy = 0; }
        void claws() { System.out.println("Vibranium claws slash!"); }
        public void primaryPower() { claws(); }
        public void ultimate() { System.out.println("WAKANDA FOREVER! Full kinetic explosion!"); }
    }

    // ===== DOCTOR STRANGE =====
    static class DoctorStrange extends Hero {
        DoctorStrange() { super("Doctor Strange"); }
        void portal() { System.out.println("Sling Ring portal opened! Orange sparks circle!"); }
        void shield() { System.out.println("Eldritch shield mandala formed!"); }
        void timeStone() { System.out.println("Time Stone: Dormammu, I've come to bargain. Time loop!"); }
        public void primaryPower() { portal(); }
        public void ultimate() { System.out.println("Mirror Dimension! Reality folds like in the movie!"); }
    }

    // ===== SCARLET WITCH =====
    static class ScarletWitch extends Hero {
        ScarletWitch() { super("Scarlet Witch"); }
        void chaosMagic() { System.out.println("Red chaos magic blast!"); }
        void mindControl() { System.out.println("Enemy mind controlled!"); }
        void flyMagic() { flying = true; System.out.println("Wanda flying with red magic!"); }
        public void primaryPower() { chaosMagic(); }
        public void ultimate() { System.out.println("You took everything from me. REALITY WARPING HEX!"); }
    }

    // ===== THANOS BOSS =====
    static class Thanos {
        int health = 1000;
        boolean hasGauntlet = true;
        void punch() { System.out.println("Thanos punch! Hero flies back!"); }
        void powerStone() { System.out.println("Power Stone purple blast!"); }
        void realityStone() { System.out.println("Reality Stone: Ground turns to bubbles!"); }
        void snap() { System.out.println("Thanos: I am inevitable. *SNAP* Half of life disappears!"); }
        void takeDamage(int dmg) {
            health -= dmg;
            System.out.println("Thanos HP: " + health);
            if (health <= 0) System.out.println("THANOS DEFEATED! Avengers win!");
        }
    }

    // ===== MAIN GAME =====
    public static void main(String[] args) {
        GUI.alert("Thanos has arrived in Minecraft!");
        List<Hero> avengers = Arrays.asList(
            new IronMan(), new Thor(), new CaptainAmerica(), new Hulk(),
            new SpiderMan(), new BlackPanther(), new DoctorStrange(), new ScarletWitch()
        );
        Thanos thanos = new Thanos();

        for (Hero h : avengers) {
            GUI.showHUD(h.name, h.health, h.energy, "Ultimate");
            h.primaryPower();
            h.ultimate();
            thanos.takeDamage(120);
            System.out.println();
        }
        thanos.snap();
        System.out.println("Avengers Complete Game - Endgame Battle Finished!");
    }
}