package Operations;

import Database.Database;
import models.User;

public interface IOOperation {
    public abstract void oper(Database db, User user);


}
