package com.example.SpringData;

import com.example.SpringData.models.OrderDetails;
import com.example.SpringData.models.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

@Component
@Profile("jdbc")
public class JDBCCommandLineRunner implements CommandLineRunner {
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    NamedParameterJdbcTemplate namedParameterJdbcTemplate;


    @Override
    public void run(String... args) throws Exception {
        System.out.println("Running JDBC command line runner");
        jdbcTemplate.execute("truncate table ORDER_DETAILS");
        insertHardCodedValue();
        insertUsingParameterd(2, "tv", "kandan", "vmp" );
        insertData(3, "tab", "Dia", "vmp" );
        deleteData(1);
        batchUpdate(4, "tab", "Dia", "vmp" );
        getValues();
        selectSingleValue(2);
        queryForList();
    }

    private void queryForList() {
        String query = """
                select customer_name from ORDER_DETAILS
                """;
        List<String> res = jdbcTemplate.queryForList(query, String.class);
        System.out.println(res);
    }

    private void selectSingleValue(int id) {
        String sql = "select * from ORDER_DETAILS where  order_id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", id);
        List<OrderDetails> res = namedParameterJdbcTemplate.query(sql, params, new OrderMapper());
        System.out.println("get single Values: " + res);
    }

    private void getValues() {
        String sql = "select * from ORDER_DETAILS";
        List<OrderDetails> res = namedParameterJdbcTemplate.query(sql, new OrderMapper());
        System.out.println("getValues: " + res);
    }

    private void batchUpdate(int i, String tab, String dia, String vmp) {
        String query = """
                insert into  ORDER_DETAILS values (:id, :tem, :name, :address)
                """;
        Map[] params = new HashMap[5];
        IntStream.range(0,5).forEach(index -> {
            params[index] = new HashMap<>();
            params[index].put("id", i+index);
            params[index].put("tem", dia+index);
            params[index].put("name", tab+index);
            params[index].put("address", vmp+index);
        });
        int[] rowCounts =  namedParameterJdbcTemplate.batchUpdate(query, params);
        System.out.println("row count: " + rowCounts);
    }

    private void deleteData(int id) {
        String query = """
                delete from ORDER_DETAILS where order_id = :id;
                """;

        Map value = new HashMap();
        value.put("id", id);
        int res = namedParameterJdbcTemplate.update(query, value);
        System.out.println(res);
    }

    private void insertData(int i, String tab, String dia, String vmp) {
        String query = """
                insert into  ORDER_DETAILS values (:id, :tem, :name, :address)
                """;

      Map value = new HashMap();
      value.put("id", i);
      value.put("tem", dia);
      value.put("name", vmp);
      value.put("address", tab);

      int res = namedParameterJdbcTemplate.update(query, value);
        System.out.println(res);
    }

    private void insertUsingParameterd(int i, String tv, String kandan, String vmp) {
        String query = """
                insert into  ORDER_DETAILS values (?, ?, ?, ?)
                """;

        int res = jdbcTemplate.update(query, ps -> {
            ps.setInt(1, i);
            ps.setString(2, tv);
            ps.setString(3, kandan);
            ps.setString(4, vmp);
        });

    }

    private void insertHardCodedValue() {
        jdbcTemplate.execute("insert into ORDER_DETAILS values(1, 'mobile','purush','chennai')");
    }
}
