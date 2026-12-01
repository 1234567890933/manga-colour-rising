.class public final synthetic Lc/d/b/a/e/a/ap;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ip;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ip;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ap;->b:Lc/d/b/a/e/a/ip;

    iput-object p2, p0, Lc/d/b/a/e/a/ap;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/ap;->b:Lc/d/b/a/e/a/ip;

    iget-object v1, p0, Lc/d/b/a/e/a/ap;->c:Ljava/lang/String;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ip;->h:Lc/d/b/a/e/a/zn;

    if-eqz v0, :cond_0

    check-cast v0, Lc/d/b/a/e/a/io;

    const-string v2, "ExoPlayerAdapter error"

    invoke-virtual {v0, v2, v1}, Lc/d/b/a/e/a/io;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void
.end method
