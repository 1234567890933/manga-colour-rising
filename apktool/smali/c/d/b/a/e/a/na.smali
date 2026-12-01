.class public final synthetic Lc/d/b/a/e/a/na;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ts;


# instance fields
.field public final a:Lc/d/b/a/e/a/ua;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ua;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/na;->a:Lc/d/b/a/e/a/ua;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/na;->a:Lc/d/b/a/e/a/ua;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/ua;->a:Lc/d/b/a/e/a/nb;

    iget-object v2, v0, Lc/d/b/a/e/a/ua;->b:Lc/d/b/a/e/a/mb;

    iget-object v0, v0, Lc/d/b/a/e/a/ua;->c:Lc/d/b/a/e/a/ha;

    sget-object v3, Lc/d/b/a/a/v/b/g1;->i:Lc/d/b/a/e/a/op1;

    new-instance v4, Lc/d/b/a/e/a/va;

    invoke-direct {v4, v1, v2, v0}, Lc/d/b/a/e/a/va;-><init>(Lc/d/b/a/e/a/nb;Lc/d/b/a/e/a/mb;Lc/d/b/a/e/a/ha;)V

    const-wide/16 v0, 0x2710

    invoke-virtual {v3, v4, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
