package no.nav.ufore.inntektsplanleggeren.logging

import ch.qos.logback.access.common.spi.IAccessEvent
import tools.jackson.core.JsonGenerator
import com.nimbusds.jwt.JWTParser
import net.logstash.logback.composite.AbstractJsonProvider
import no.nav.ufore.inntektsplanleggeren.util.NAV_IDENT

class AuthorizationJsonProvider : AbstractJsonProvider<IAccessEvent>() {

    override fun writeTo(generator: JsonGenerator, event: IAccessEvent) {
        event.getRequestHeader("Authorization")?.let { auth ->
            if (auth.startsWith("Bearer ")) {
                val token = auth.removePrefix("Bearer ").trim()
                try {
                    val jwt = JWTParser.parse(token)
                    jwt.jwtClaimsSet.getStringClaim("NAVident")?.let { navIdent ->
                        generator.writeStringProperty(NAV_IDENT, navIdent)
                    }
                } catch (e: Exception) {
                    //Trenger ingen videre håndtering
                }
            }
        }
    }
}