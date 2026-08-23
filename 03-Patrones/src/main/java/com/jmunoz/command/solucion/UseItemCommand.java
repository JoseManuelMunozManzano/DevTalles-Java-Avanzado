package com.jmunoz.command.solucion;

public class UseItemCommand implements Command {

    private Player player;

    public UseItemCommand(Player player) {
        this.player = player;
    }

    @Override
    public void execute() {
        player.useItem();
    }

    @Override
    public void undo() {
        System.out.println("Dejé de usar el item");
    }
}
