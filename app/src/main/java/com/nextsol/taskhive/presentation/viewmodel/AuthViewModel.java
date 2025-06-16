package com.nextsol.taskhive.presentation.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;





public class AuthViewModel extends ViewModel {/*
    public final AuthRepository authRepository;

    public final MutableLiveData<Boolean> loginSuccess = new MutableLiveData<>();
    public final MutableLiveData<String> loginError    = new MutableLiveData<>();

    public LiveData<Boolean> getLoginSuccess() { return loginSuccess; }
    public LiveData<String>  getLoginError()   { return loginError;   }

    @Inject
    public AuthViewModel(AuthRepository authRepository){
        this.authRepository = authRepository;
    }

    public void login(String regNo, String password){

        authRepository.signIn(regNo, password, new AuthRepository.AuthCallback() {
            @Override
            public void onSuccess(String userId) {
                loginSuccess.setValue(true);
            }

            @Override
            public void onFailure(String errorMessage) {
                loginError.setValue(errorMessage);
            }
        });
    }
*/
}
