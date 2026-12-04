package no.nav.hjelpemidler.oppgave.listener.oppgave

import no.nav.hjelpemidler.domain.enhet.Enhetsnummer
import no.nav.hjelpemidler.domain.kodeverk.Tema
import no.nav.hjelpemidler.domain.tilgang.NavIdent
import no.nav.hjelpemidler.oppgave.hendelse.EksternOppgavehendelse
import no.nav.hjelpemidler.oppgave.hendelse.EksternOppgavehendelse.Hendelse
import no.nav.hjelpemidler.oppgave.hendelse.EksternOppgavehendelse.Oppgave
import no.nav.hjelpemidler.oppgave.hendelse.EksternOppgavehendelse.Oppgave.Behandlingsperiode
import no.nav.hjelpemidler.oppgave.hendelse.EksternOppgavehendelse.Oppgave.Bruker
import no.nav.hjelpemidler.oppgave.hendelse.EksternOppgavehendelse.Oppgave.Fordeling
import no.nav.hjelpemidler.oppgave.hendelse.EksternOppgavehendelse.Oppgave.Kategorisering
import no.nav.hjelpemidler.oppgave.hendelse.EksternOppgavehendelse.UtførtAv
import no.nav.hjelpemidler.oppgave.kodeverk.Oppgaveprioritet
import no.nav.hjelpemidler.oppgave.kodeverk.Oppgavetype
import java.time.LocalDate
import java.time.LocalDateTime

fun lagEksternOppgavehendelse(oppgaveId: Long = 1): EksternOppgavehendelse =
    EksternOppgavehendelse(
        hendelse = Hendelse(
            hendelsestype = Hendelse.Type.OPPGAVE_OPPRETTET,
            tidspunkt = LocalDateTime.of(2024, 9, 20, 10, 0, 0),
        ),
        utførtAv = UtførtAv(
            id = NavIdent("Z999999"),
            enhet = Enhetsnummer("9999"),
        ),
        Oppgave(
            oppgaveId = oppgaveId.toString(),
            versjon = 1,
            fordeling = Fordeling(
                enhet = Enhetsnummer("9999"),
                mappeId = "9999",
                medarbeiderId = NavIdent("Z999999"),
            ),
            kategorisering = Kategorisering(
                tema = Tema.HJE,
                oppgavetype = Oppgavetype.BEHANDLE_SAK,
                behandlingstema = "",
                behandlingstype = "",
                prioritet = Oppgaveprioritet.HØY,
            ),
            behandlingsperiode = Behandlingsperiode(
                aktiv = LocalDate.of(2024, 9, 20),
                frist = LocalDate.of(2024, 9, 27),
            ),
            bruker = Bruker(
                ident = "12345678901",
                identType = Bruker.IdentType.FOLKEREGISTERIDENT,
            ),
        )
    )
