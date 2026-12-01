.class public final Lc/d/b/a/e/a/cd2;
.super Ljava/lang/Exception;
.source ""


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static a(Ljava/io/IOException;)Lc/d/b/a/e/a/cd2;
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/cd2;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static b(Ljava/lang/RuntimeException;)Lc/d/b/a/e/a/cd2;
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/cd2;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/cd2;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method
