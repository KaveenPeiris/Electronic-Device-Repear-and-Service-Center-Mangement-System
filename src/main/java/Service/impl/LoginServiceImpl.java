package Service.impl;

import Model.entity.UserEntity;
import Repository.LoginRepository;
import Service.LoginService;

public class LoginServiceImpl implements LoginService {

    LoginRepository loginRepository = new LoginRepository();

    public boolean checkLoginDetails(String userName, String Password){
        UserEntity usersEntity = loginRepository.checkUserNameandPassword(userName, Password);

        if (usersEntity.getUsername().equals(userName)& usersEntity.getPassword().equals(Password)){
            return true;

        }

        return false;
    }

    public void sampleMethods(){

    }
}
