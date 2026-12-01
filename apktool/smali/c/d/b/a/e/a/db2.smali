.class public final Lc/d/b/a/e/a/db2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/eb2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/eb2;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/db2;->b:Lc/d/b/a/e/a/eb2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/db2;->b:Lc/d/b/a/e/a/eb2;

    iget-object v0, v0, Lc/d/b/a/e/a/eb2;->a:Landroid/content/Context;

    invoke-static {v0}, Lc/d/b/a/e/a/w2;->a(Landroid/content/Context;)V

    return-void
.end method
