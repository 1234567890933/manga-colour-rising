.class public final synthetic Lc/d/b/a/e/a/vr;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/c/a;


# direct methods
.method public constructor <init>(Lc/d/b/a/c/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/vr;->b:Lc/d/b/a/c/a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/vr;->b:Lc/d/b/a/c/a;

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->v:Lc/d/b/a/e/a/ig;

    .line 2
    invoke-interface {v1, v0}, Lc/d/b/a/e/a/ig;->D(Lc/d/b/a/c/a;)V

    return-void
.end method
