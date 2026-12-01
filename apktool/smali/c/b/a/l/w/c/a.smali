.class public Lc/b/a/l/w/c/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/l/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<DataType:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/l/q<",
        "TDataType;",
        "Landroid/graphics/drawable/BitmapDrawable;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/l/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/l/q<",
            "TDataType;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Landroid/content/res/Resources;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;Lc/b/a/l/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources;",
            "Lc/b/a/l/q<",
            "TDataType;",
            "Landroid/graphics/Bitmap;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    iput-object p1, p0, Lc/b/a/l/w/c/a;->b:Landroid/content/res/Resources;

    iput-object p2, p0, Lc/b/a/l/w/c/a;->a:Lc/b/a/l/q;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/l/o;)Lc/b/a/l/u/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TDataType;II",
            "Lc/b/a/l/o;",
            ")",
            "Lc/b/a/l/u/w<",
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/b/a/l/w/c/a;->a:Lc/b/a/l/q;

    invoke-interface {v0, p1, p2, p3, p4}, Lc/b/a/l/q;->a(Ljava/lang/Object;IILc/b/a/l/o;)Lc/b/a/l/u/w;

    move-result-object p1

    iget-object p2, p0, Lc/b/a/l/w/c/a;->b:Landroid/content/res/Resources;

    invoke-static {p2, p1}, Lc/b/a/l/w/c/u;->e(Landroid/content/res/Resources;Lc/b/a/l/u/w;)Lc/b/a/l/u/w;

    move-result-object p1

    return-object p1
.end method

.method public b(Ljava/lang/Object;Lc/b/a/l/o;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TDataType;",
            "Lc/b/a/l/o;",
            ")Z"
        }
    .end annotation

    iget-object v0, p0, Lc/b/a/l/w/c/a;->a:Lc/b/a/l/q;

    invoke-interface {v0, p1, p2}, Lc/b/a/l/q;->b(Ljava/lang/Object;Lc/b/a/l/o;)Z

    move-result p1

    return p1
.end method
