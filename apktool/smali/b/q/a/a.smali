.class public abstract Lb/q/a/a;
.super Ljava/lang/Object;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b(Lb/p/g;)Lb/q/a/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lb/p/g;",
            ":",
            "Lb/p/w;",
            ">(TT;)",
            "Lb/q/a/a;"
        }
    .end annotation

    new-instance v0, Lb/q/a/b;

    move-object v1, p0

    check-cast v1, Lb/p/w;

    invoke-interface {v1}, Lb/p/w;->j()Lb/p/v;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Lb/q/a/b;-><init>(Lb/p/g;Lb/p/v;)V

    return-object v0
.end method


# virtual methods
.method public abstract a(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method
