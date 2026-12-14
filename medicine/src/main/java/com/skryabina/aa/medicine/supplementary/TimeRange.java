package skryabina.aa.task.supplementary;

import org.hibernate.usertype.UserType;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Range;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.util.AbstractMap;
import java.util.Set;


public class TimeRange  extends AbstractMap<String, LocalTime> {
    private LocalTime lower;
    private LocalTime upper;


    public TimeRange( LocalTime lower, LocalTime upper){
        this.lower=lower;
        this.upper=upper;
    }

    @Override
    public @NonNull Set<Entry<String, LocalTime>> entrySet() {
        return Set.of();
    }

    public String toString(){
        return "["+lower+","+upper+"]";
    }

}


