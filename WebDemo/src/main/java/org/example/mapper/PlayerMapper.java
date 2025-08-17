package org.example.mapper;

import org.example.entity.Player;

import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PlayerMapper {
    String url = "jdbc:mysql://localhost:3306/game?useSSL=false&serverTimezone=UTC";
    String username = "root";
    String password = "123456";
    //数据层
    public List<Player> GetPlayerList(){
        List<Player> Players = new ArrayList<>();



        Connection conn = null; // 数据库连接
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DriverManager.getConnection(url, username, password);
            //预编译语句
            String sql = "select * from player";
            ps = conn.prepareStatement(sql); // 预编译语句对象

            //执行查询语句
            rs = ps.executeQuery();

            //遍历结果集,手动映射到实体类
            while (rs.next()) {
                Player player = new Player();
                player.setId(rs.getInt("id"));
                player.setName(rs.getString("name"));
                player.setSex(rs.getString("sex"));
                player.setEmail(rs.getString("email"));
                player.setLevel(rs.getInt("level"));
                player.setExp(rs.getInt("exp"));
                player.setGold(rs.getDouble("gold"));
                Players.add(player);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return Players;
    }
    public Player GetPlayerByName(String name){
        //判断name是否为空
        if (name == null || name.trim().equals("")){
            return null;
        }
        name = name.trim();
        Player player = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DriverManager.getConnection(url, username, password);
            String sql = "select * from player where name = ?";
            ps = conn.prepareStatement(sql);
            //手动映射参数
            ps.setString(1, name);
            rs = ps.executeQuery();
            //手动映射结果集
            if (rs.next()) {
                player = new Player();
                player.setId(rs.getInt("id"));
                player.setName(rs.getString("name"));
                player.setSex(rs.getString("sex"));
                player.setEmail(rs.getString("email"));
                player.setLevel(rs.getInt("level"));
                player.setExp(rs.getInt("exp"));
                player.setGold(rs.getDouble("gold"));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return player;
    }
}
