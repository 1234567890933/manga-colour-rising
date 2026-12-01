.class public final Lc/d/b/a/e/a/ao1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/bo1;


# static fields
.field public static final a:Lc/d/b/a/e/a/w01;


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lc/d/b/a/e/a/w01;->r0()Lc/d/b/a/e/a/xl0;

    move-result-object v0

    .line 1
    iget-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->g()V

    const/4 v1, 0x0

    iput-boolean v1, v0, Lc/d/b/a/e/a/u42;->d:Z

    :cond_0
    iget-object v1, v0, Lc/d/b/a/e/a/u42;->c:Lc/d/b/a/e/a/x42;

    check-cast v1, Lc/d/b/a/e/a/w01;

    const-string v2, "E"

    invoke-static {v1, v2}, Lc/d/b/a/e/a/w01;->v(Lc/d/b/a/e/a/w01;Ljava/lang/String;)V

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/u42;->i()Lc/d/b/a/e/a/x42;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/w01;

    sput-object v0, Lc/d/b/a/e/a/ao1;->a:Lc/d/b/a/e/a/w01;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/w01;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/ao1;->a:Lc/d/b/a/e/a/w01;

    return-object v0
.end method
