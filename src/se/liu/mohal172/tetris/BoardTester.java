package se.liu.mohal172.tetris;

/**
  A board tester for testing the BoardToTextConverter

 */

public class BoardTester
{
    public static void main(String[] args) {


	Board board1 = new Board(20, 40);
       BoardToTextConverter.convertToText(board1);
       new TetrisViewerOld(board1).show();



    }
    }