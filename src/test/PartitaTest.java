package test;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.ambienti.Labirinto;
import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.giocatore.Giocatore;

public class PartitaTest {
	private Partita partita;
	private Giocatore giocatore;
	private Labirinto labirinto;
	@Before
	public void setUp() {
		partita = new Partita();
		giocatore = partita.getGiocatore();
		labirinto = partita.getLabirinto();
	}
	
	//test per vinta
	@Test
	public void PartitaAppenaIniziata_NonDeveEssereVinta() {
		assertFalse("all'inizio non si dovrebbe aver già vinto", partita.vinta());
	}
	
	@Test
	public void ParitaVinta_DeveRestituireTrue() {
		Stanza vincente = labirinto.getStanzaVincente();
		partita.setStanzaCorrente(vincente);
		assertTrue("dovrebbe risultare vittoria", partita.vinta());
	}
	
	@Test
	public void StanzaGenerica_NonDeveEssereVinta() {
		Stanza stanzaGenerica = new Stanza("N19");
		partita.setStanzaCorrente(stanzaGenerica);
		assertFalse("Non dovrebbe risultare vittoria", partita.vinta());
	}
	
	
	//test per isFinita
	@Test
	public void PartitaAppenaIniziata_NonDeveFinireSubito() {
		assertFalse("non dovrebbe finire subito", partita.isFinita());
	}
	
	@Test
	public void ComandoFine_DeveTerminareLaPartita() {
		partita.setFinita();
		assertTrue("la partita dovrebbe essere conclusa", partita.isFinita());
	}
	
	@Test
	public void FinitiCFU_PartitaDeveFinire() {
		giocatore.setCfu(0);
		assertTrue("senza CFU la partita dovrebbe finire", partita.isFinita());
	}

}
