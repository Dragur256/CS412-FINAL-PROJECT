public static void main(String[] args){
    UserGUI gui=new UserGUI();
    UserController controller=new UserController(gui);
    gui.initializeUI();
}