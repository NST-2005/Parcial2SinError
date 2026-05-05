package tests;

import static org.junit.Assert.assertThrows;

import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import logica.Parcial;

	public class ParcialTest {
		
		
		@BeforeEach
		public void setUp()
		{
			int b = 5 ;
			int e= 4 ;
			int operacion= b^e;	
			
			Parcial parcial= new Parcial( b, e, operacion);
		}
		
		@Test
		public int getB() {
			

			assertTrue(getB()== 5);
			
		}
			
		public int getE() {
			
			assertTrue(getE()==4);
			
		}
		
		public int getOperacion() {
			assertTrue(getOperacion()==25);
			
		}
			
		@Test
		public int enterosAPotencia(int b, int e) {
			
			
			int nuevaPotencia = enterosAPotencia(5, 2);
			
			assertTrue(getOperacion() == 25);
			
		}
		
		@Test
		public int  enterosAPotenciaB0(int b, int e) {
			
			int nuevaPotencia = enterosAPotencia(5, 2);
			
			assertThrows(Exception.class, () -> {
				parcial.enterosAPotencia(0, 2);
			});
			
		}
		
		@Test
		public int enterosAPotenciaResultado1paraB(int b, int e) {
			int nuevaPotencia = enterosAPotencia(1, 2);
			
			assertTrue(getOperacion()==1);
		}
		
		@Test
		public int enterosAPotenciaResultado1parae(int b, int e) {
			int nuevaPotencia = enterosAPotencia(5, 0);
			
			assertTrue(getOperacion()==1);
		}
		
		@Test
		public int enterosAPotenciaE1(int b, int e) {
			int nuevaPotencia = enterosAPotencia(5, 1);
			
			assertTrue(getOperacion()==5);
		}



	}

