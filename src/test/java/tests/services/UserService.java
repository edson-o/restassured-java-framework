package tests.services;

import core.client.BaseClient;
import core.config.ConfigManager;
import core.models.User;
import io.restassured.response.Response;

public class UserService extends BaseClient {

    private static final String BASE_PATH = ConfigManager.BASE_URL + "/users";

    public Response getUser(int id) {
        return get(BASE_PATH + "/" + id);
    }

    public Response createUser(User user) {
        return post(BASE_PATH, user);
    }

    public Response updateUser(int id, User user) {
        return put(BASE_PATH + "/" + id, user);
    }

    public Response patchUser(int id, User user) {
        return patch(BASE_PATH + "/" + id, user);
    }

    public Response deleteUser(int id) {
        return delete(BASE_PATH + "/" + id);
    }
}