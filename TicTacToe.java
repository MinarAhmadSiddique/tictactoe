package com.example.toctac;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class TicTacToe implements EventHandler<ActionEvent> {
    private int[][] Tic;
    private HBox root;

    private Button b00,b01,b02,b10,b11,b12,b20,b21,b22;
    private Button Labelname;
    private int turn;

    public TicTacToe()
    {
        int n=3;
        Tic=new int[n][n];
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                Tic[i][j]=-1;
            }
        }
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.println(Tic[i][j]);
            }
        }

        b00=new Button("");
        b00.setMinHeight(70);
        b00.setMinWidth(50);
        b00.setOnAction(this);

        b01=new Button("");
        b01.setMinHeight(70);
        b01.setMinWidth(50);
        b01.setOnAction(this);

        b02=new Button("");
        b02.setMinHeight(70);
        b02.setMinWidth(50);
        b02.setOnAction(this);

        b10=new Button("");
        b10.setMinHeight(70);
        b10.setMinWidth(50);
        b10.setOnAction(this);

        b11=new Button("");
        b11.setMinHeight(70);
        b11.setMinWidth(50);
        b11.setOnAction(this);

        b12=new Button("");
        b12.setMinHeight(70);
        b12.setMinWidth(50);
        b12.setOnAction(this);

        b20=new Button("");
        b20.setMinHeight(70);
        b20.setMinWidth(50);
        b20.setOnAction(this);

        b21=new Button("");
        b21.setMinHeight(70);
        b21.setMinWidth(50);
        b21.setOnAction(this);

        b22=new Button("");
        b22.setMinHeight(70);
        b22.setMinWidth(50);
        b22.setOnAction(this);

        Labelname=new Button("Tic Tac Toe");
        Labelname.setMinWidth(100);
        Labelname.setMinHeight(70);
        Labelname.setOnAction(this);


        HBox b1,b2,b3,b4,b5,b6,b7,b8,b9;
        VBox N;

        VBox v1,v2,v3;
        b1=new HBox();
        b1.getChildren().add(b00);
        b1.setMinWidth(50);
        b1.setMinHeight(70);
        b2=new HBox();
        b2.getChildren().add(b01);
        b2.setMinWidth(50);
        b2.setMinHeight(70);
        b3=new HBox();
        b3.getChildren().add(b02);
        b3.setMinWidth(50);
        b3.setMinHeight(70);
        b4=new HBox();
        b4.getChildren().add(b10);
        b4.setMinWidth(50);
        b4.setMinHeight(70);
        b5=new HBox();
        b5.getChildren().add(b11);
        b5.setMinWidth(50);
        b5.setMinHeight(70);
        b6=new HBox();
        b6.getChildren().add(b12);
        b6.setMinWidth(50);
        b6.setMinHeight(70);
        b7=new HBox();
        b7.getChildren().add(b20);
        b7.setMinWidth(50);
        b7.setMinHeight(70);
        b8=new HBox();
        b8.getChildren().add(b21);
        b8.setMinWidth(50);
        b8.setMinHeight(70);
        b9=new HBox();
        b9.getChildren().add(b22);
        b9.setMinWidth(50);
        b9.setMinHeight(70);

        v1=new VBox();
        v1.setSpacing(5);
        v2=new VBox();
        v2.setSpacing(5);
        v3=new VBox();
        v3.setSpacing(5);

        v1.getChildren().addAll(b1,b2,b3);
        v2.getChildren().addAll(b4,b5,b6);
        v3.getChildren().addAll(b7,b8,b9);

        N= new VBox();
        N.setSpacing(10);
        N.getChildren().add(Labelname);
        root=new HBox();
        root.getChildren().addAll(N,v1,v2,v3);
        root.setSpacing(5);


    }
    public Pane getRoot()
    {
        return root;
    }

    public boolean Winner() {

        for (int i = 0; i < 3; i++) {
            if (Tic[i][0] != -1 && Tic[i][0] == Tic[i][1] && Tic[i][1] == Tic[i][2]) {
                System.out.println("Player " + Tic[i][0] + " wins!");
                Labelname.setText("Player " + Tic[i][0] + " wins!");
                return true;
            }
        }

        for (int i = 0; i < 3; i++) {
            if (Tic[0][i] != -1 && Tic[0][i] == Tic[1][i] && Tic[1][i] == Tic[2][i]) {
                System.out.println("Player " + Tic[0][i] + " wins!");
                Labelname.setText("Player " + Tic[0][i] + " wins!");
                return true;
            }
        }

        if (Tic[0][0] != -1 && Tic[0][0] == Tic[1][1] && Tic[1][1] == Tic[2][2]) {
            System.out.println("Player " + Tic[0][0] + " wins!");
            Labelname.setText("Player " + Tic[0][0] + " wins!");
            return true;
        }
        if (Tic[0][2] != -1 && Tic[0][2] == Tic[1][1] && Tic[1][1] == Tic[2][0]) {
            System.out.println("Player " + Tic[0][2] + " wins!");
            Labelname.setText("Player " + Tic[0][2] + " wins!");
            return true;
        }
        return false;
    }

    @Override
    public void handle(ActionEvent event)
    {
                if (event.getSource()==b00) {
                    if(Tic[0][0]==-1) {
                        if(turn==1) {
                            Tic[0][0] = 1;
                            b00.setText("" + Tic[0][0]);
                            turn=0;
                            Winner();
                        }else {
                            Tic[0][0] = 0;
                            b00.setText("" + Tic[0][0]);
                            turn=1;
                            Winner();
                        }
                    }
                } else if (event.getSource()==b01) {
                    if(Tic[0][1]==-1) {
                        if(turn==1) {
                            Tic[0][1] = 1;
                            b01.setText("" + Tic[0][1]);
                            turn=0;
                            Winner();
                        }else {
                            Tic[0][1] = 0;
                            b01.setText("" + Tic[0][1]);
                            turn=1;
                            Winner();
                        }
                    }
                } else if (event.getSource()==b02) {
                    if(Tic[0][2]==-1) {
                        if(turn==1) {
                            Tic[0][2] = 1;
                            b02.setText("" + Tic[0][2]);
                            turn=0;
                            Winner();
                        }else {
                            Tic[0][2] = 0;
                            b02.setText("" + Tic[0][2]);
                            turn=1;
                            Winner();
                        }
                    }
                } else if (event.getSource()==b10) {
                    if(Tic[1][0]==-1) {
                        if(turn==1) {
                            Tic[1][0] = 1;
                            b10.setText("" + Tic[1][0]);
                            turn=0;
                            Winner();
                        }else {
                            Tic[1][0] = 0;
                            b10.setText("" + Tic[1][0]);
                            turn=1;
                            Winner();
                        }
                    }
                } else if (event.getSource()==b11) {
                    if(Tic[1][1]==-1) {
                        if(turn==1) {
                            Tic[1][1] = 1;
                            b11.setText("" + Tic[1][1]);
                            turn=0;
                            Winner();
                        }else {
                            Tic[1][1] = 0;
                            b11.setText("" + Tic[1][1]);
                            turn=1;
                            Winner();
                        }
                    }
                } else if (event.getSource()==b12) {
                    if(Tic[1][2]==-1) {
                        if(turn==1) {
                            Tic[1][2] = 1;
                            b12.setText("" + Tic[1][2]);
                            turn=0;
                            Winner();
                        }else {
                            Tic[1][2] = 0;
                            b12.setText("" + Tic[1][2]);
                            turn=1;
                            Winner();
                        }
                    }
                } else if (event.getSource()==b20) {
                    if(Tic[2][0]==-1) {
                        if(turn==1) {
                            Tic[2][0] = 1;
                            b20.setText("" + Tic[2][0]);
                            turn=0;
                            Winner();
                        }else {
                            Tic[2][0] = 0;
                            b20.setText("" + Tic[2][0]);
                            turn=1;
                            Winner();
                        }
                    }
                } else if (event.getSource()==b21) {
                    if(Tic[2][1]==-1) {
                        if(turn==1) {
                            Tic[2][1] = 1;
                            b21.setText("" + Tic[2][1]);
                            turn=0;
                            Winner();
                        }else {
                            Tic[2][1] = 0;
                            b21.setText("" + Tic[2][1]);
                            turn=1;
                            Winner();
                        }
                    }
                } else if (event.getSource()==b22) {
                    if(Tic[2][2]==-1) {
                        if(turn==1) {
                            Tic[2][2] = 1;
                            b22.setText("" + Tic[2][2]);
                            turn=0;
                            Winner();
                        }else {
                            Tic[2][2] = 0;
                            b22.setText("" + Tic[2][2]);
                            turn=1;
                            Winner();
                        }
                    }
                }
    }
}
