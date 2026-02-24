package uygar.sim;

public class Plant implements Cell{

    long growth;

    public Plant() {
        this.growth = 0;
    }

    @Override
    public int priority() {
        return 0;
    }

    @Override
    public CellSymbol getSymbol() {
        return CellSymbol.PLANT;
    }

    @Override
    public void tick(Cell[] cells, Cell[] newCells, int width, int height, int x, int y) {

        newCells[y * width + x] = this;

        growth += RandomGenerator.nextInt(SimConfig.plantMinGrowth,SimConfig.plantMaxGrowth);

        boolean b = true;

        while(b && growth >= SimConfig.plantReproductionCost){

            Plant p = new Plant();
            b = p.place(cells, newCells, width, height, x, y);

            if(b){
                growth -= SimConfig.plantReproductionCost;
            }
        }
    }

}
