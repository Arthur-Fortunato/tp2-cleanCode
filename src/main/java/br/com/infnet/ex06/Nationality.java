package br.com.infnet.ex06;

import java.util.Arrays;
import java.util.List;

public enum Nationality {
    DUTCH {
        @Override
        public List<Color> getColors() {
            return Arrays.asList(Color.RED, Color.WHITE, Color.BLUE);
        }
    },
    GERMAN {
        @Override
        public List<Color> getColors() {
            return Arrays.asList(Color.BLACK, Color.RED, Color.YELLOW);
        }
    },
    BELGIAN {
        @Override
        public List<Color> getColors() {
            return Arrays.asList(Color.BLACK, Color.YELLOW, Color.RED);
        }
    },
    FRENCH {
        @Override
        public List<Color> getColors() {
            return Arrays.asList(Color.BLUE, Color.WHITE, Color.RED);
        }
    },
    ITALIAN {
        @Override
        public List<Color> getColors() {
            return Arrays.asList(Color.GREEN, Color.WHITE, Color.RED);
        }
    },
    UNCLASSIFIED {
        @Override
        public List<Color> getColors() {
            return Arrays.asList(Color.GRAY);
        }
    };

    public abstract List<Color> getColors();
}
