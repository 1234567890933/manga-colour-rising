.class public final Lc/d/b/a/e/a/cv0;
.super Ljava/util/TimerTask;
.source ""


# instance fields
.field public final synthetic b:Landroid/app/AlertDialog;

.field public final synthetic c:Ljava/util/Timer;

.field public final synthetic d:Lc/d/b/a/a/v/a/o;


# direct methods
.method public constructor <init>(Landroid/app/AlertDialog;Ljava/util/Timer;Lc/d/b/a/a/v/a/o;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/cv0;->b:Landroid/app/AlertDialog;

    iput-object p2, p0, Lc/d/b/a/e/a/cv0;->c:Ljava/util/Timer;

    iput-object p3, p0, Lc/d/b/a/e/a/cv0;->d:Lc/d/b/a/a/v/a/o;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/cv0;->b:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->dismiss()V

    iget-object v0, p0, Lc/d/b/a/e/a/cv0;->c:Ljava/util/Timer;

    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    iget-object v0, p0, Lc/d/b/a/e/a/cv0;->d:Lc/d/b/a/a/v/a/o;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc/d/b/a/a/v/a/o;->a()V

    :cond_0
    return-void
.end method
