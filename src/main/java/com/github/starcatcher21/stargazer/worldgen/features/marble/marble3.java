package com.github.starcatcher21.stargazer.worldgen.features.marble;

import com.github.starcatcher21.stargazer.block.register.Wander;
import com.github.starcatcher21.starlib.worldgen.features.trees.Tree;

public class marble3 {
    public static void init(Tree tree) {
        tree.addReplacableBlock(Wander.CRYOSTONE.get());
        tree.addLogPos(0, 0, 0);
        tree.addLogPos(0, 0, 1);
        tree.addLogPos(0, 0, -1);
        tree.addLogPos(1, 0, 0);
        tree.addLogPos(1, 0, 1);
        tree.addLogPos(-1, 0, 0);
        tree.addLogPos(-1, 0, -1);
        tree.addLogPos(-1, 0, 1);
        tree.addLogPos(1, 0, -1);
        tree.addLogPos(0, 1, 0);
        tree.addLogPos(0, 1, 1);
        tree.addLogPos(0, 1, -1);
        tree.addLogPos(1, 1, 0);
        tree.addLogPos(1, 1, 1);
        tree.addLogPos(-1, 1, 0);
        tree.addLogPos(-1, 1, -1);
        tree.addLogPos(-1, 1, 1);
        tree.addLogPos(1, 1, -1);
        tree.addLogPos(0, -1, 0);
        tree.addLogPos(0, -1, 1);
        tree.addLogPos(0, -1, -1);
        tree.addLogPos(1, -1, 0);
        tree.addLogPos(1, -1, 1);
        tree.addLogPos(-1, -1, 0);
        tree.addLogPos(-1, -1, -1);
        tree.addLogPos(-1, -1, 1);
        tree.addLogPos(1, -1, -1);
        tree.addLogPos(-2, -2, -2);
        tree.addLogPos(-2, -2, 2);
        tree.addLogPos(2, -2, -2);
        tree.addLogPos(2, -2, 2);
        tree.addLogPos(-2, 2, -2);
        tree.addLogPos(-2, 2, 2);
        tree.addLogPos(2, 2, -2);
        tree.addLogPos(2, 2, 2);
    }
}
