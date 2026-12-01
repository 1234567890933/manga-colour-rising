.class public final synthetic Lc/d/b/a/e/a/hk1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ik1;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ik1;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/hk1;->b:Lc/d/b/a/e/a/ik1;

    iput-object p2, p0, Lc/d/b/a/e/a/hk1;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/hk1;->b:Lc/d/b/a/e/a/ik1;

    iget-object v1, p0, Lc/d/b/a/e/a/hk1;->c:Ljava/lang/String;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ik1;->b:Lc/d/b/a/e/a/sm;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/sm;->g(Ljava/lang/String;)V

    return-void
.end method
