package com.example.gameoflife;

import java.io.*;
import java.util.*;

public class GameOfLife {
    private boolean[][] grid;
    private boolean[][] previousGrid;
    private int rows;
    private int cols;
    private int generation;
    
    public GameOfLife(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.generation = 0;
        this.grid = new boolean[rows][cols];
        this.previousGrid = new boolean[rows][cols];
    }
    
    public void nextGeneration() {
        // Store current state as previous
        for (int i = 0; i < rows; i++) {
            System.arraycopy(grid[i], 0, previousGrid[i], 0, cols);
        }
        
        boolean[][] newGrid = new boolean[rows][cols];
        
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int neighbors = countNeighbors(row, col);
                
                if (grid[row][col]) {
                    // Live cell
                    newGrid[row][col] = neighbors == 2 || neighbors == 3;
                } else {
                    // Dead cell
                    newGrid[row][col] = neighbors == 3;
                }
            }
        }
        
        grid = newGrid;
        generation++;
    }
    
    private int countNeighbors(int row, int col) {
        int count = 0;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue;
                
                int newRow = row + dr;
                int newCol = col + dc;
                
                if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols) {
                    if (grid[newRow][newCol]) count++;
                }
            }
        }
        return count;
    }
    
    public boolean isAlive(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return grid[row][col];
        }
        return false;
    }
    
    public boolean wasAlive(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return previousGrid[row][col];
        }
        return false;
    }
    
    public void setCell(int row, int col, boolean alive) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            grid[row][col] = alive;
        }
    }
    
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }
    
    public void clear() {
        for (int row = 0; row < rows; row++) {
            Arrays.fill(grid[row], false);
            Arrays.fill(previousGrid[row], false);
        }
        generation = 0;
    }
    
    public void randomize(double density) {
        Random random = new Random();
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                grid[row][col] = random.nextDouble() < density;
            }
        }
        generation = 0;
    }
    
    public void resize(int newRows, int newCols) {
        boolean[][] newGrid = new boolean[newRows][newCols];
        boolean[][] newPreviousGrid = new boolean[newRows][newCols];
        
        // Copy existing data
        int copyRows = Math.min(rows, newRows);
        int copyCols = Math.min(cols, newCols);
        
        for (int row = 0; row < copyRows; row++) {
            System.arraycopy(grid[row], 0, newGrid[row], 0, copyCols);
            System.arraycopy(previousGrid[row], 0, newPreviousGrid[row], 0, copyCols);
        }
        
        this.rows = newRows;
        this.cols = newCols;
        this.grid = newGrid;
        this.previousGrid = newPreviousGrid;
    }
    
    public void insertPattern(String patternName, int centerRow, int centerCol) {
        int[][] pattern = getPattern(patternName);
        if (pattern == null) return;
        
        int startRow = centerRow - pattern.length / 2;
        int startCol = centerCol - pattern[0].length / 2;
        
        for (int row = 0; row < pattern.length; row++) {
            for (int col = 0; col < pattern[row].length; col++) {
                int targetRow = startRow + row;
                int targetCol = startCol + col;
                
                if (isValidPosition(targetRow, targetCol)) {
                    grid[targetRow][targetCol] = pattern[row][col] == 1;
                }
            }
        }
    }
    
    private int[][] getPattern(String patternName) {
        switch (patternName) {
            case "Glider":
                return new int[][] {
                    {0, 1, 0},
                    {0, 0, 1},
                    {1, 1, 1}
                };
                
            case "Lightweight Spaceship":
                return new int[][] {
                    {1, 0, 0, 1, 0},
                    {0, 0, 0, 0, 1},
                    {1, 0, 0, 0, 1},
                    {0, 1, 1, 1, 1}
                };
                
            case "Gosper Glider Gun":
                return new int[][] {
                    {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,1,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,0,1,1,0,0,0,0,0,0,1,1,0,0,0,0,0,0,0,0,0,0,0,0,1,1},
                    {0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,1,0,0,0,0,1,1,0,0,0,0,0,0,0,0,0,0,0,0,1,1},
                    {1,1,0,0,0,0,0,0,0,0,1,0,0,0,0,0,1,0,0,0,1,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
                    {1,1,0,0,0,0,0,0,0,0,1,0,0,0,1,0,1,1,0,0,0,0,1,0,1,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,1,0,0,0,0,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,0,1,1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}
                };
                
            case "Pulsar":
                return new int[][] {
                    {0,0,1,1,1,0,0,0,1,1,1,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,0,0},
                    {1,0,0,0,0,1,0,1,0,0,0,0,1},
                    {1,0,0,0,0,1,0,1,0,0,0,0,1},
                    {1,0,0,0,0,1,0,1,0,0,0,0,1},
                    {0,0,1,1,1,0,0,0,1,1,1,0,0},
                    {0,0,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,1,1,1,0,0,0,1,1,1,0,0},
                    {1,0,0,0,0,1,0,1,0,0,0,0,1},
                    {1,0,0,0,0,1,0,1,0,0,0,0,1},
                    {1,0,0,0,0,1,0,1,0,0,0,0,1},
                    {0,0,0,0,0,0,0,0,0,0,0,0,0},
                    {0,0,1,1,1,0,0,0,1,1,1,0,0}
                };
                
            case "Beacon":
                return new int[][] {
                    {1,1,0,0},
                    {1,1,0,0},
                    {0,0,1,1},
                    {0,0,1,1}
                };
                
            case "Toad":
                return new int[][] {
                    {0,1,1,1},
                    {1,1,1,0}
                };
                
            case "Blinker":
                return new int[][] {
                    {1},
                    {1},
                    {1}
                };
                
            case "Block":
                return new int[][] {
                    {1,1},
                    {1,1}
                };
                
            case "Beehive":
                return new int[][] {
                    {0,1,1,0},
                    {1,0,0,1},
                    {0,1,1,0}
                };
                
            case "Loaf":
                return new int[][] {
                    {0,1,1,0},
                    {1,0,0,1},
                    {0,1,0,1},
                    {0,0,1,0}
                };
                
            case "Boat":
                return new int[][] {
                    {1,1,0},
                    {1,0,1},
                    {0,1,0}
                };
                
            default:
                return null;
        }
    }
    
    public void saveToFile(File file) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.println(rows);
            writer.println(cols);
            writer.println(generation);
            
            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < cols; col++) {
                    writer.print(grid[row][col] ? "1" : "0");
                }
                writer.println();
            }
        } catch (IOException e) {
            System.err.println("Error saving file: " + e.getMessage());
        }
    }
    
    public void loadFromFile(File file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            int newRows = Integer.parseInt(reader.readLine());
            int newCols = Integer.parseInt(reader.readLine());
            int newGeneration = Integer.parseInt(reader.readLine());
            
            resize(newRows, newCols);
            this.generation = newGeneration;
            
            for (int row = 0; row < rows; row++) {
                String line = reader.readLine();
                for (int col = 0; col < cols && col < line.length(); col++) {
                    grid[row][col] = line.charAt(col) == '1';
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading file: " + e.getMessage());
        }
    }
    
    public int getPopulation() {
        int count = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col]) count++;
            }
        }
        return count;
    }
    
    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public int getGeneration() { return generation; }
} 