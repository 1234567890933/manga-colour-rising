.class public final Lc/d/b/a/e/a/jo;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lc/d/b/a/e/a/so;

.field public final c:Landroid/view/ViewGroup;

.field public d:Lc/d/b/a/e/a/io;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/ViewGroup;Lc/d/b/a/e/a/ir;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    :cond_0
    iput-object p1, p0, Lc/d/b/a/e/a/jo;->a:Landroid/content/Context;

    iput-object p2, p0, Lc/d/b/a/e/a/jo;->c:Landroid/view/ViewGroup;

    iput-object p3, p0, Lc/d/b/a/e/a/jo;->b:Lc/d/b/a/e/a/so;

    const/4 p1, 0x0

    iput-object p1, p0, Lc/d/b/a/e/a/jo;->d:Lc/d/b/a/e/a/io;

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/io;
    .locals 1

    const-string v0, "getAdVideoUnderlay must be called from the UI thread."

    invoke-static {v0}, Lb/v/c;->e(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/jo;->d:Lc/d/b/a/e/a/io;

    return-object v0
.end method
