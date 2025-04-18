# patient-lookup-log — audit trail for patients

Logs every decision for the patients to an append-only file, with no images, and can purge by age.

## When to use this

- Reception captures a patient's face and the record opens on a match instead of a name search.
- You want everything on the phone, with no server round trip
- You are happy to read and change about a dozen small Kotlin files

## When not to

- You need to check ID documents as well. Use https://github.com/faceonlive/idv-agent instead.
- You need central matching across many sites. This keeps its data on one device.
- You need a security-certified product. This is example code.

## Setup

The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`. Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync. Plug in an arm64 phone and run the `app` configuration. Identify a few photos, then watch the history fill. *Purge* removes old entries.

## Under the hood

`AuditLog` appends one JSON line per decision (time, person id, similarity, liveness, outcome) to the app's private storage, rotates the file by size, and offers `purgeOlderThan(days)`. Images are never written; the log stores numbers and ids only.

Built on the on-device FaceOnLive SDK ([Android SDK](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness SDK](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)). Nothing is uploaded for the check itself.
