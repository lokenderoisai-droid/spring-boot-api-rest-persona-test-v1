package org.dao.impl;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/*
 * MODULO CORE: INYECCION DE DEPENDENCIAS A TRAVES DE LA ANOTACION @AUTOWIRED
 */

@Component // CONVIERTE LA CLASEEN UN BEAN <bean id="".....
public class DaoImpl {

	@Autowired
	private DataSource dataSource; // es una fuente de datos

	// GET Y SET
	public DataSource getDataSource() {
		return dataSource;
	}

	public void setDataSource(DataSource dataSource) {
		this.dataSource = dataSource;
	}
	
	// QUERY
	public void consultaGeneralS_Region() throws IOException, SQLException {
		Connection connection = null;
		try {
			// ESTABLECE CONN A BD
			connection = dataSource.getConnection();
			
			// QUERY
			String sql = "SELECT * FROM S_REGION";
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rSet = ps.executeQuery();
			
			while (rSet.next()) {
				System.out.println(rSet.getInt("id")+","+rSet.getString("name"));
				
			}
			
		} catch (Exception e) {
			System.out.println("Exception: " + e.getMessage());
		}finally {
			connection.close();
		}
	}
	
	
}
