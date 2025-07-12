package com.ektoplasm.ygoholograms.block.entity;

public enum BattlePosition {
    UP_ATTACK,
    UP_DEFENSE,
    DOWN_ATTACK,
    DOWN_DEFENSE;

    public static BattlePosition fromOrdinal(int ordinal) {
        if (ordinal == 0) {
            return UP_ATTACK;
        } else if (ordinal == 1) {
            return UP_DEFENSE;
        } else if (ordinal == 2) {
            return DOWN_ATTACK;
        } else {
            return DOWN_DEFENSE;
        }
    }

    public boolean isFaceUp() { return this == UP_ATTACK || this == UP_DEFENSE; }
    public boolean isFaceDown() { return !isFaceUp(); }
    public boolean isAttack() { return this == UP_ATTACK || this == DOWN_ATTACK; }
    public boolean isDefense() { return !isAttack(); }
}
