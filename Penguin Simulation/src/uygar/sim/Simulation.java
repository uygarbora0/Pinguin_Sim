package uygar.sim;

public class Simulation {
	private Cell[] cells;
	private int width;
	private int height;

	public Simulation(Cell[] cells, int width, int height) {
		this.width = width;
		this.height = height;
		this.cells = cells;
	}

	/** Simuliert einen Tick des Spiels:
	 *  Erst nehmen alle MovingCells Nahrung zu sich,
	 *  dann wird auf allen Cells die tick()-Methode aufgerufen.
	 */
	public void tick() {
		// Erstelle eine Kopie von cells
		Cell[] copyOfCells = new Cell[cells.length];
		for (int i = 0; i < copyOfCells.length; i++) {
			copyOfCells[i] = cells[i];
		}

		// Rufe auf jeder Instanz von MovingCell in cells eat() auf
		for (int i = 0; i < cells.length; i++) {
			if (cells[i] != null && cells[i] instanceof MovingCell) {
				int x = i % width;
				int y = i / width;
				MovingCell movingCell = (MovingCell) cells[i];
				movingCell.eat(cells, copyOfCells, width, height, x, y);
			}
		}

		// Fülle das ursprüngliche Array this.cells mit lauter null-Einträgen
		for (int i = 0; i < cells.length; i++) {
			cells[i] = null;
		}

		// Führe auf jeder Cell aus copyOfCells tick aus
		for (int i = 0; i < copyOfCells.length; i++) {
			if (copyOfCells[i] != null) {
				int x = i % width;
				int y = i / width;
				copyOfCells[i].tick(copyOfCells, this.cells, width, height, x, y);
			}
		}
	}
}
