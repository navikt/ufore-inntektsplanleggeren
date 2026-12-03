import { useEffect, useState } from 'react'

const BASE_PATH = '/uforetrygd/selvbetjening/inntektsplanleggeren'

type Nedetid = {
    enabled: boolean
    egendefinertTekst?: string
}

type Toggles = {
    'inntektsplanleggeren.nedetid': boolean
    egendefinertTekst?: string
}

export function useNedetid(): Nedetid {
    const [nedetid, setNedetid] = useState<Nedetid>({ enabled: false })

    useEffect(() => {
        fetch(`${BASE_PATH}/toggles`)
            .then((res) => {
                if (!res.ok) throw new Error(`Klarte ikke hente toggles: ${res.status}`)
                return res.json()
            })
            .then((toggles: Toggles) =>
                setNedetid({
                    enabled: !!toggles['inntektsplanleggeren.nedetid'],
                    egendefinertTekst: toggles.egendefinertTekst,
                })
            )
            .catch(() => setNedetid({ enabled: false }))
    }, [])

    return nedetid
}
