.class public final synthetic Lc/d/b/a/e/a/gb0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ir;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ir;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/gb0;->b:Lc/d/b/a/e/a/ir;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/gb0;->b:Lc/d/b/a/e/a/ir;

    invoke-interface {v0}, Lc/d/b/a/e/a/ir;->destroy()V

    return-void
.end method
