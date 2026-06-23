package ttce.r600.composecatchup.native

class NativeLib {
    external fun getNativeKey(): String

    companion object {
        init {
            System.loadLibrary("composecatchup")
        }
    }
}
