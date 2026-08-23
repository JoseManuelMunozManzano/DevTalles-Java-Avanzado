package com.jmunoz.command.solucion;

public class RunCommand implements Command {

    private Player player;

    public RunCommand(Player player) {
        this.player = player;
    }

    @Override
    public void execute() {
        player.run();
    }

    @Override
    public void undo() {
        System.out.println("Dejé de correr");
    }
}
