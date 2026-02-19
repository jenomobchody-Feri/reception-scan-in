# Camera gate for the reception

Watches the live camera at the reception and reports one decision per visitor per cooldown window.

## When to use this

- Records which approved visitors came and went without anyone writing in a book.
- You want everything on the phone, with no server round trip
- You are happy to read and change about a dozen small Kotlin files

## When not to

- You need to check ID documents as well. Use https://github.com/faceonlive/idv-agent instead.
- You need central matching across many sites. This keeps its data on one device.
- You need a security-certified product. This is example code.

## Setup

Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`. Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`). Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync. Deploy to a phone, not an emulator. Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

## Under the hood

A CameraX `ImageAnalysis` analyzer throttles frames, converts each with `CameraFrameUtils.fromImageProxy`, and runs `FaceGallery.identify` on the engine worker with liveness on. A per-person cooldown stops one person triggering a stream of decisions.

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.
