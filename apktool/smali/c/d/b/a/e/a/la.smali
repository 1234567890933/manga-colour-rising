.class public final synthetic Lc/d/b/a/e/a/la;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/pa;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/pa;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/la;->b:Lc/d/b/a/e/a/pa;

    iput-object p2, p0, Lc/d/b/a/e/a/la;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/la;->b:Lc/d/b/a/e/a/pa;

    iget-object v1, p0, Lc/d/b/a/e/a/la;->c:Ljava/lang/String;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/pa;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/ir;->loadUrl(Ljava/lang/String;)V

    return-void
.end method
