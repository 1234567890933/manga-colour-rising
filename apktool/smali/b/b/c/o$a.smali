.class public Lb/b/c/o$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/i/j/e$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/b/c/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lb/b/c/o;


# direct methods
.method public constructor <init>(Lb/b/c/o;)V
    .locals 0

    iput-object p1, p0, Lb/b/c/o$a;->b:Lb/b/c/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public e(Landroid/view/KeyEvent;)Z
    .locals 1

    iget-object v0, p0, Lb/b/c/o$a;->b:Lb/b/c/o;

    invoke-virtual {v0, p1}, Lb/b/c/o;->b(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method
