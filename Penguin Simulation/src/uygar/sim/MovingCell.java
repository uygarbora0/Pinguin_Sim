package uygar.sim;

public abstract class MovingCell implements Cell{

    long food;

    public MovingCell() {
        this.food = initialFood();
    }

    public abstract boolean canEat(Cell other);
    public abstract int foodConsumption();
    public abstract int consumedFood();
    public abstract int reproductionCost();
    public abstract int initialFood();
    public abstract Cell getNew();


    public void move(Cell[] cells, Cell[] newCells, int width, int height, int x, int y){

        int val = RandomGenerator.nextInt(9);
        int oldIndex = y * width + x;
        int xForAim;
        int yForAim;

        if(val == 0){
            xForAim = x - 1;
            yForAim = y -1;
        } else if(val == 1){
            xForAim = x;
            yForAim = y - 1;
        } else if(val == 2){
            xForAim = x + 1;
            yForAim = y - 1;
        } else if (val == 3){
            xForAim = x - 1;
            yForAim = y;
        }else if(val == 4){
            xForAim = x;
            yForAim = y;
        }else if(val == 5){
            xForAim = x + 1;
            yForAim = y;
        }else if(val == 6){
            xForAim = x - 1;
            yForAim = y + 1;
        }else if(val == 7){
            xForAim = x;
            yForAim = y + 1;
        } else{
            xForAim = x + 1;
            yForAim = y + 1;
        }

        int newIndex = yForAim * width + xForAim;

        if(xForAim < width && xForAim >= 0 && yForAim < height && yForAim >= 0){

            if(cells[newIndex] == null && newCells[newIndex] == null){

                newCells[newIndex] = this;
                cells[oldIndex] = null;

            } else{

                newCells[oldIndex] = this;
            }

        } else{

            newCells[oldIndex] = this;
        }
    }


    public void eat(Cell[] cells, Cell[] newCells, int width, int height, int x, int y){

        int xForAim;
        int yForAim;

        for (int i = 0; i < 9; i++) {

            if(i == 0){
                xForAim = x - 1;
                yForAim = y -1;
            } else if(i == 1){
                xForAim = x;
                yForAim = y - 1;
            } else if(i == 2){
                xForAim = x + 1;
                yForAim = y - 1;
            } else if (i == 3){
                xForAim = x - 1;
                yForAim = y;
            }else if(i == 4){
                xForAim = x;
                yForAim = y;
            }else if(i == 5){
                xForAim = x + 1;
                yForAim = y;
            }else if(i == 6){
                xForAim = x - 1;
                yForAim = y + 1;
            }else if(i == 7){
                xForAim = x;
                yForAim = y + 1;
            } else{
                xForAim = x + 1;
                yForAim = y + 1;
            }

            int eatIndex = yForAim * width + xForAim;

            if(xForAim < width && xForAim >= 0 && yForAim < height && yForAim >= 0){

               if(canEat(cells[eatIndex])){

                   newCells[eatIndex] = null;
                   food += consumedFood();
               }
            }
        }
    }

    @Override
    public int priority() {
        return 1;
    }

    @Override
    public CellSymbol getSymbol() {
        return null;
    }

    @Override
    public void tick(Cell[] cells, Cell[] newCells, int width, int height, int x, int y) {

        if(food >= reproductionCost()){

            Cell cell = getNew();
           boolean b = cell.place(cells, newCells, width, height, x, y);

           if(b){
               food = initialFood();
           }
        }

        food = food - foodConsumption();

        if(food > 0){
            move(cells, newCells, width, height, x, y);
        }

    }
}
