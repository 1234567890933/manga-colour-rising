.class public final Lc/d/b/a/f/b/p8;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/f/b/m8;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/m8;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/p8;->b:Lc/d/b/a/f/b/m8;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/f/b/p8;->b:Lc/d/b/a/f/b/m8;

    iget-object v0, v0, Lc/d/b/a/f/b/m8;->c:Lc/d/b/a/f/b/s7;

    const/4 v1, 0x0

    .line 1
    iput-object v1, v0, Lc/d/b/a/f/b/s7;->d:Lc/d/b/a/f/b/k3;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/f/b/s7;->H()V

    return-void
.end method
