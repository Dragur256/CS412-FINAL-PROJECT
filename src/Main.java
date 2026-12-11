public static void main(String[] args){
    UserGUI gui=new UserGUI();
    UserController controller=new UserController(gui);

    User tmpUser=new User();
    tmpUser.setUsername("Bobby");
    tmpUser.setPassword("uma123");
    LoggedUser.loggedUsername=tmpUser.getUsername();
    //LoggedUser.isAdmin=true;
    //UserController.registerUser(tmpUser);
    gui.initializeUI();
}