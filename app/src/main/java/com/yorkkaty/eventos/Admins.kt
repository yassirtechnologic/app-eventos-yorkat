package com.yorkkaty.eventos

/**
 * Clase que define los administradores autorizados de la app.
 * Puedes añadir correos o UID de Firebase si lo prefieres.
 */
object Admins {

    // ✅ Lista de correos permitidos
    val ALLOWED_EMAILS: Set<String> = setOf(
        "mquintana2111@gmail.com",
        "carvajalyork89@gmail.com",
        "yorkat@gmail.com",
        "yassir.technologic@gmail.com",
        "eventos@yorkandkat.com"
    )

    // ✅ Lista opcional de UID de Firebase (si quieres validar por UID)
    val ALLOWED_UIDS: Set<String> = setOf(
        "Jn2NSwj98zfyGuf6qS8L1PRUzoV2", // mquintana2111@gmail.com
        "JulyJxXbisP1FBQvwraq4yPdxG92", // carvajalyork89@gmail.com
        "QCO5ZiUMetNizEu09vZRkqI6NH12"  // yorkat@gmail.com
    )

    /**
     * Comprueba si el correo o UID pertenece a un administrador válido.
     * @param email correo del usuario actual (FirebaseAuth.getInstance().currentUser?.email)
     * @param uid   UID del usuario actual (FirebaseAuth.getInstance().currentUser?.uid)
     */
    fun isAllowed(email: String?, uid: String? = null): Boolean {
        val cleanEmail = email?.trim()?.lowercase()
        val cleanUid = uid?.trim()
        return when {
            cleanEmail != null && ALLOWED_EMAILS.contains(cleanEmail) -> true
            cleanUid != null && ALLOWED_UIDS.contains(cleanUid) -> true
            else -> false
        }
    }
}





