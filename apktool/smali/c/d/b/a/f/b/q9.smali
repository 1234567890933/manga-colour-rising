.class public final Lc/d/b/a/f/b/q9;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/f/b/ba;

.field public final synthetic b:Lc/d/b/a/f/b/m9;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/m9;Lc/d/b/a/f/b/ba;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/q9;->b:Lc/d/b/a/f/b/m9;

    iput-object p2, p0, Lc/d/b/a/f/b/q9;->a:Lc/d/b/a/f/b/ba;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lc/d/b/a/e/d/v8;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/f/b/q9;->b:Lc/d/b/a/f/b/m9;

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/m9;->j:Lc/d/b/a/f/b/w4;

    .line 2
    iget-object v0, v0, Lc/d/b/a/f/b/w4;->g:Lc/d/b/a/f/b/c;

    .line 3
    sget-object v1, Lc/d/b/a/f/b/r;->J0:Lc/d/b/a/f/b/l3;

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/c;->j(Lc/d/b/a/f/b/l3;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/f/b/q9;->b:Lc/d/b/a/f/b/m9;

    iget-object v1, p0, Lc/d/b/a/f/b/q9;->a:Lc/d/b/a/f/b/ba;

    iget-object v1, v1, Lc/d/b/a/f/b/ba;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/m9;->a(Ljava/lang/String;)Lc/d/b/a/f/b/d;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/d;->k()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/f/b/q9;->a:Lc/d/b/a/f/b/ba;

    iget-object v0, v0, Lc/d/b/a/f/b/ba;->x:Ljava/lang/String;

    invoke-static {v0}, Lc/d/b/a/f/b/d;->b(Ljava/lang/String;)Lc/d/b/a/f/b/d;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/d;->k()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    iget-object v0, p0, Lc/d/b/a/f/b/q9;->b:Lc/d/b/a/f/b/m9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->l()Lc/d/b/a/f/b/s3;

    move-result-object v0

    .line 4
    iget-object v0, v0, Lc/d/b/a/f/b/s3;->n:Lc/d/b/a/f/b/u3;

    const-string v1, "Analytics storage consent denied. Returning null app instance id"

    .line 5
    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/u3;->a(Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0

    :cond_1
    iget-object v0, p0, Lc/d/b/a/f/b/q9;->b:Lc/d/b/a/f/b/m9;

    iget-object v1, p0, Lc/d/b/a/f/b/q9;->a:Lc/d/b/a/f/b/ba;

    invoke-virtual {v0, v1}, Lc/d/b/a/f/b/m9;->G(Lc/d/b/a/f/b/ba;)Lc/d/b/a/f/b/c4;

    move-result-object v0

    invoke-virtual {v0}, Lc/d/b/a/f/b/c4;->s()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
