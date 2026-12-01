.class public final Lc/d/b/a/e/a/iv1;
.super Lc/d/b/a/e/a/cu1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/b/a/e/a/cu1<",
        "Lc/d/b/a/e/a/st1;",
        "Lc/d/b/a/e/a/ky1;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    invoke-direct {p0, p1}, Lc/d/b/a/e/a/cu1;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lc/d/b/a/e/a/ky1;

    new-instance v0, Lc/d/b/a/e/a/v12;

    invoke-virtual {p1}, Lc/d/b/a/e/a/ky1;->w()Lc/d/b/a/e/a/x32;

    move-result-object p1

    invoke-virtual {p1}, Lc/d/b/a/e/a/x32;->H()[B

    move-result-object p1

    invoke-direct {v0, p1}, Lc/d/b/a/e/a/v12;-><init>([B)V

    return-object v0
.end method
