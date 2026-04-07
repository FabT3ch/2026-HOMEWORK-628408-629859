package test;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;

public class StanzaTest {
	private Stanza stanza;
	private Attrezzo attrezzo;
	/*@BeforeClass
	*public static void setUpBeforeClass() throws Exception {
	*}
	*/
	@Before
	public void setUp() {
		stanza = new Stanza("placeholder");
		attrezzo = new Attrezzo("martello", 5);
	}
	
	
	//test per has Attrezzo
	@Test
	public void stanzaVuotaNonHaAttrezzi() {
		boolean prova = stanza.hasAttrezzo("martello");
		assertEquals("la stanza dovrebbe essere vuota", false, prova);
	}
	
	@Test
	public void stanzaConUnAttrezzo_LoHa() {
		stanza.addAttrezzo(attrezzo);
		//
		assertTrue("deve avere la spada", stanza.hasAttrezzo("martello"));
	}
	
	@Test
	public void attrezzoAppenaAggiunto_VerificaPresenza() {
		stanza.addAttrezzo(attrezzo);
		assertTrue("ci deve essere l'attrezzo", stanza.hasAttrezzo("martello"));
	}
	
	
	//test per add attrezzo
	@Test
	public void stanzaVuota_siDeveAggiungerePrimo() {
		assertTrue("si deve poter aggiungere un primo strumento", stanza.addAttrezzo(attrezzo));
	}
	
	@Test
	public void stanzaQuasiPiena_SiDeveAggiungere() {
		for(int i = 0; i < 9; i++) {
			stanza.addAttrezzo(attrezzo); 
		}
		assertTrue("si dovrebbe aggiungere", stanza.addAttrezzo(attrezzo));
	}
	
	@Test
	public void stanzaPiena_ImpossibileAggiungereAttrezzo() {
		for(int i = 0; i < 10; i++) {
			stanza.addAttrezzo(attrezzo); 
		}
		assertFalse("non si dovrebbe aggiungere", stanza.addAttrezzo(attrezzo));
	}
	
	
	//test per impostaStanzaAdiacente
	@Test
	public void impostaStanzaCorretta() {
		Stanza stanza2 = new Stanza("ds2");
		stanza.impostaStanzaAdiacente("sud", stanza2);
		assertEquals("a sud dovrebbe esserci la ds2", stanza2, stanza.getStanzaAdiacente("sud"));
	}
	
	@Test
	public void aggiornaStanza_DirezionePrecedentementeOccupata() {
		Stanza stanza2 = new Stanza("ds2");
		Stanza stanza3 = new Stanza("N18");
		stanza.impostaStanzaAdiacente("sud", stanza2);
		stanza.impostaStanzaAdiacente("sud", stanza3);
		assertEquals("a sud dovrebbe esserci la N18", stanza3, stanza.getStanzaAdiacente("sud"));
	}
	
	@Test
	public void stanzaPiena_ErrorePerQuintaDirezione() {
		stanza.impostaStanzaAdiacente("nord", new Stanza("N14"));
		stanza.impostaStanzaAdiacente("sud", new Stanza("N15"));
		stanza.impostaStanzaAdiacente("ovest", new Stanza("N16"));
		stanza.impostaStanzaAdiacente("est", new Stanza("N17"));
		stanza.impostaStanzaAdiacente("nord-est", new Stanza("N18"));
		assertNull("dovrebbe dare null pointer per la quinta stanza",
				   stanza.getStanzaAdiacente("nord-est"));
	} 

}
