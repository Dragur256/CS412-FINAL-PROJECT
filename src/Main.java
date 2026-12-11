public static void main(String[] args){
    UserGUI gui=new UserGUI();
    UserController controller=new UserController(gui);
    LoggedUser.loggedUsername="Bobby";
    LoggedUser.isAdmin=false;
    gui.initializeUI();
}