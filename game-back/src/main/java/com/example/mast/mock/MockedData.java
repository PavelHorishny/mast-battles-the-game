package com.example.mast.mock;

import com.example.mast.model.Coordinates;
import com.example.mast.model.FortificationType;

import java.util.*;

public class MockedData {
/*    public static final ArrayList<Coordinates> _FIRST_PLAYER_FORT_POSITIONS = new ArrayList<>() {
        {
            add(new Coordinates(0,26));
            add(new Coordinates(4,7));
            add(new Coordinates(5,21));
            add(new Coordinates(7,23));
            add(new Coordinates(8,15));
            add(new Coordinates(10,28));
            add(new Coordinates(11,5));
        }
    };*/
    public static final Map<FortificationType,List<Coordinates>> FIRST_PLAYER_FORT_POSITIONS = new HashMap<>() {
        {
            put(FortificationType.ROYAL_PORT,List.of(new Coordinates(0,26)));
            put(FortificationType.SECOND_LINE_FORT,List.of(new Coordinates(4,7),new Coordinates(5,21),new Coordinates(7,23)));
            put(FortificationType.FIRST_LINE_FORT,List.of(new Coordinates(8,15),new Coordinates(10,28),new Coordinates(11,5)));
        }
    };

    public static final Map<FortificationType,List<Coordinates>> SECOND_PLAYER_FORT_POSITIONS = new HashMap<>() {
        {
            put(FortificationType.ROYAL_PORT,List.of(new Coordinates(33,7)));
            put(FortificationType.SECOND_LINE_FORT,List.of(new Coordinates(32,12),new Coordinates(30,19),new Coordinates(27,6)));
            put(FortificationType.FIRST_LINE_FORT,List.of(new Coordinates(24,16),new Coordinates(23,25),new Coordinates(22,3)));
        }
    };

/*    public static final ArrayList<Coordinates> _SECOND_PLAYER_FORT_POSITIONS = new ArrayList<>() {
        {
            add(new Coordinates(33,7));
            add(new Coordinates(32,12));
            add(new Coordinates(30,19));
            add(new Coordinates(27,6));
            add(new Coordinates(24,16));
            add(new Coordinates(23,25));
            add(new Coordinates(22,3));
        }
    };*/

    /**
     * List of names for fortifications
     * */

    public static final List<String> FORTIFICATIONS_NAMES = new ArrayList<>(){{
        add("Fort Alexander");
        add("Fort Constantin");
        add("Fort Denison");
        add("Fort Drum");
        add("Fort Jefferson");
        add("Fort Louvois");
        add("Fort Sumter");
        add("Fort de Bertheaume");
        add("St. Helen's Fort");
        add("Fort Mahon");
        add("Fort National");
        add("Stack Rock Fort");
    }};

    /**
     * List of royal port names*/

    public static final List<String> ROYAL_PORTS_NAME = new ArrayList<>(){{
        add("Horse Sand Fort");
        add("Fort Gaines");
        add("Fort McHenry");
        add("Fort Delaware");
    }};

    /**
     * List of three decker ship of the lines names*/

    public static final List<String> THREE_DECKER_SHIP_OF_LINE_NAMES = new ArrayList<>(){{
        add("HMS Britannia");
        add("HMS Prince");
        add("HMS Royal Sovereign");
        add("HMS Queen");
        add("HMS Victory");
    }};

    /**
     * List of two-decker ship of the line names*/

    public static final List<String> TWO_DECKER_SHIPS_OF_THE_LINE_NAMES = new ArrayList<>(){{
        add("Nottingham");
        add("Mary");
        add("York");
        add("Medway");
        add("Pembroke");
        add("Exeter");
        add("Windsor");
        add("Kingstone");
        add("Sunderland");
    }};

    /**
     * List of frigate names*/

    public static final List<String> FRIGATE_NAMES = new ArrayList<>(){{
        add("Jules");
        add("Sirene");
        add("Flamand");
        add("Cheval Marin");
        add("Le Havre");
        add("Provencal");
        add("Dunkerquios");
    }};

    /**
     * List of tender names*/

    public static final List<String> TENDER_NAMES = new ArrayList<>(){{
        add("Andrey");
        add("Dionisy");
        add("Cherepaha");
        add("Speshny");
    }};

    /**
     * List of brig names*/

    public static final List<String> BRIG_NAMES = new ArrayList<>(){{
        add("Meteor");
        add("Mastiff");
        add("Manly");
        add("Rattler");
        add("Staunch");
        add("Hecate");
        add("Gallant");
        add("Griper");
        add("Furnace");
        add("Defender");
    }};

    /**
     * List of galleon names*/

    public static final List<String> GALLEON_NAMES = new ArrayList<>(){{
        add("Trinidad");
        add("San Salvador");
        add("Manuela");
        add("La Lavia");
        add("Santa Ana");
        add("Santa Luzia");
    }};

    /**
     * List of steam frigate names*/

    public static final List <String> STEAM_FRIGATE_NAMES = new ArrayList<>(){{
        add("Roanoke");
        add("Niagara");
    }};

    /**
     * List of naval battery names*/

    public static final List <String> NAVAL_BATTERY_NAMES = new ArrayList<>(){{
        add("Kremlin");
        add("Pervenets");
    }};

    /**
     * List of galleys names*/

    public static final List <String> GALLEY_NAMES = new ArrayList<>(){{
        add("Alarm");
        add("Arbuthnot");
        add("Comet");
        add("Pigot");
        add("Viper");
        add("La Reale");
        add("Corona Ottomana");
        add("Lupa");
    }};

    /**
     * List of steam corvette names*/

    public static final List <String> STEAM_CORVETTE_NAMES = new ArrayList<>(){{
        add("La Dragon");
        add("Duplex");
    }};

    /**
     * List of monitor names*/

    public static final List <String> MONITOR_NAMES = new ArrayList<>(){{
        add("Latnik");
        add("Canonicus");
    }};

    /**
     * List of steamship names*/

    public static final List <String> STEAMSHIP_NAMES = new ArrayList<>(){{
        add("Rhynland");
        add("Malabar");
        add("Faith");
        add("Queen Mary");
        add("Explorer");
        add("Escambia");
        add("Lady Wicklow");
        add("Kyarra");
        add("Peleus");
        add("Jeddah");
        add("Delhi");
        add("Hibernia");
    }};

    public static final ArrayList<Coordinates> LAND = new ArrayList<>() {
        {
            add(new Coordinates(0, 22));
            add(new Coordinates(0, 21));
            add(new Coordinates(0, 23));
            add(new Coordinates(0, 24));
            add(new Coordinates(0, 25));
            add(new Coordinates(0, 26));
            add(new Coordinates(0, 27));
            add(new Coordinates(0, 28));
            add(new Coordinates(0, 29));
            add(new Coordinates(0, 30));
            add(new Coordinates(0, 31));
            add(new Coordinates(1, 28));
            add(new Coordinates(1, 29));
            add(new Coordinates(1, 30));
            add(new Coordinates(1, 31));
            add(new Coordinates(2, 7));
            add(new Coordinates(2, 8));
            add(new Coordinates(2, 31));
            add(new Coordinates(3, 0));
            add(new Coordinates(3, 6));
            add(new Coordinates(3, 7));
            add(new Coordinates(3, 8));
            add(new Coordinates(3, 9));
            add(new Coordinates(4, 0));
            add(new Coordinates(4, 7));
            add(new Coordinates(4, 8));
            add(new Coordinates(4, 22));
            add(new Coordinates(4, 23));
            add(new Coordinates(4, 24));
            add(new Coordinates(5, 21));
            add(new Coordinates(5, 22));
            add(new Coordinates(5, 23));
            add(new Coordinates(5, 24));
            add(new Coordinates(5, 31));
            add(new Coordinates(6, 12));
            add(new Coordinates(6, 13));
            add(new Coordinates(6, 21));
            add(new Coordinates(6, 22));
            add(new Coordinates(6, 23));
            add(new Coordinates(6, 24));
            add(new Coordinates(6, 30));
            add(new Coordinates(6, 31));
            add(new Coordinates(7, 12));
            add(new Coordinates(7, 13));
            add(new Coordinates(7, 14));
            add(new Coordinates(7, 15));
            add(new Coordinates(7, 23));
            add(new Coordinates(7, 24));
            add(new Coordinates(7, 29));
            add(new Coordinates(7, 30));
            add(new Coordinates(7, 31));
            add(new Coordinates(8, 10));
            add(new Coordinates(8, 11));
            add(new Coordinates(8, 12));
            add(new Coordinates(8, 13));
            add(new Coordinates(8, 14));
            add(new Coordinates(8, 15));
            add(new Coordinates(8, 29));
            add(new Coordinates(8, 30));
            add(new Coordinates(8, 31));
            add(new Coordinates(9, 7));
            add(new Coordinates(9, 8));
            add(new Coordinates(9, 9));
            add(new Coordinates(9, 10));
            add(new Coordinates(9, 11));
            add(new Coordinates(9, 12));
            add(new Coordinates(9, 13));
            add(new Coordinates(9, 28));
            add(new Coordinates(9, 29));
            add(new Coordinates(9, 30));
            add(new Coordinates(9, 31));
            add(new Coordinates(10, 6));
            add(new Coordinates(10, 7));
            add(new Coordinates(10, 8));
            add(new Coordinates(10, 9));
            add(new Coordinates(10, 10));
            add(new Coordinates(10, 11));
            add(new Coordinates(10, 28));
            add(new Coordinates(10, 29));
            add(new Coordinates(10, 30));
            add(new Coordinates(10, 31));
            add(new Coordinates(11, 5));
            add(new Coordinates(11, 6));
            add(new Coordinates(11, 7));
            add(new Coordinates(11, 8));
            add(new Coordinates(11, 9));
            add(new Coordinates(11, 10));
            add(new Coordinates(11, 30));
            add(new Coordinates(11, 31));
            add(new Coordinates(12, 7));
            add(new Coordinates(12, 8));
            add(new Coordinates(12, 31));
            add(new Coordinates(15, 13));
            add(new Coordinates(15, 14));
            add(new Coordinates(15, 23));
            add(new Coordinates(15, 24));
            add(new Coordinates(15, 25));
            add(new Coordinates(15, 26));
            add(new Coordinates(15, 27));
            add(new Coordinates(16, 13));
            add(new Coordinates(16, 14));
            add(new Coordinates(16, 24));
            add(new Coordinates(16, 25));
            add(new Coordinates(16, 26));
            add(new Coordinates(16, 27));
            add(new Coordinates(17, 12));
            add(new Coordinates(17, 13));
            add(new Coordinates(17, 26));
            add(new Coordinates(17, 27));
            add(new Coordinates(18, 10));
            add(new Coordinates(18, 11));
            add(new Coordinates(18, 12));
            add(new Coordinates(18, 13));
            add(new Coordinates(18, 26));
            add(new Coordinates(18, 27));
            add(new Coordinates(18, 28));
            add(new Coordinates(18, 29));
            add(new Coordinates(19, 10));
            add(new Coordinates(19, 11));
            add(new Coordinates(20, 10));
            add(new Coordinates(20, 11));
            add(new Coordinates(21, 8));
            add(new Coordinates(21, 9));
            add(new Coordinates(21, 10));
            add(new Coordinates(21, 11));
            add(new Coordinates(22, 3));
            add(new Coordinates(23, 2));
            add(new Coordinates(23, 3));
            add(new Coordinates(23, 4));
            add(new Coordinates(23, 5));
            add(new Coordinates(23, 5));
            add(new Coordinates(23, 25));
            add(new Coordinates(23, 26));
            add(new Coordinates(23, 27));
            add(new Coordinates(24, 1));
            add(new Coordinates(24, 2));
            add(new Coordinates(24, 3));
            add(new Coordinates(24, 4));
            add(new Coordinates(24, 5));
            add(new Coordinates(24, 16));
            add(new Coordinates(24, 25));
            add(new Coordinates(24, 26));
            add(new Coordinates(24, 27));
            add(new Coordinates(24, 28));
            add(new Coordinates(24, 29));
            add(new Coordinates(25, 1));
            add(new Coordinates(25, 2));
            add(new Coordinates(25, 3));
            add(new Coordinates(25, 4));
            add(new Coordinates(25, 5));
            add(new Coordinates(25, 14));
            add(new Coordinates(25, 15));
            add(new Coordinates(25, 16));
            add(new Coordinates(25, 17));
            add(new Coordinates(25, 26));
            add(new Coordinates(25, 27));
            add(new Coordinates(25, 28));
            add(new Coordinates(25, 29));
            add(new Coordinates(25, 30));
            add(new Coordinates(26, 1));
            add(new Coordinates(26, 2));
            add(new Coordinates(26, 3));
            add(new Coordinates(26, 4));
            add(new Coordinates(26, 5));
            add(new Coordinates(26, 12));
            add(new Coordinates(26, 13));
            add(new Coordinates(26, 14));
            add(new Coordinates(26, 15));
            add(new Coordinates(26, 16));
            add(new Coordinates(26, 17));
            add(new Coordinates(26, 26));
            add(new Coordinates(26, 27));
            add(new Coordinates(26, 28));
            add(new Coordinates(26, 29));
            add(new Coordinates(26, 30));
            add(new Coordinates(27, 2));
            add(new Coordinates(27, 3));
            add(new Coordinates(27, 4));
            add(new Coordinates(27, 5));
            add(new Coordinates(27, 6));
            add(new Coordinates(27, 14));
            add(new Coordinates(27, 15));
            add(new Coordinates(27, 16));
            add(new Coordinates(27, 28));
            add(new Coordinates(27, 29));
            add(new Coordinates(28, 4));
            add(new Coordinates(28, 5));
            add(new Coordinates(28, 14));
            add(new Coordinates(28, 28));
            add(new Coordinates(28, 29));
            add(new Coordinates(30, 19));
            add(new Coordinates(30, 20));
            add(new Coordinates(31, 18));
            add(new Coordinates(31, 19));
            add(new Coordinates(31, 20));
            add(new Coordinates(31, 21));
            add(new Coordinates(31, 22));
            add(new Coordinates(32, 12));
            add(new Coordinates(32, 13));
            add(new Coordinates(32, 20));
            add(new Coordinates(32, 21));
            add(new Coordinates(32, 22));
            add(new Coordinates(32, 23));
            add(new Coordinates(33, 3));
            add(new Coordinates(33, 4));
            add(new Coordinates(33, 5));
            add(new Coordinates(33, 6));
            add(new Coordinates(33, 7));
            add(new Coordinates(33, 8));
            add(new Coordinates(33, 9));
            add(new Coordinates(33, 10));
            add(new Coordinates(33, 11));
            add(new Coordinates(33, 12));
            add(new Coordinates(33, 13));
            add(new Coordinates(33, 14));
            add(new Coordinates(33, 15));
            add(new Coordinates(33, 22));
            add(new Coordinates(33, 23));
        }
    };

}
