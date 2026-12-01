.class public final Ltech/maryandrew/mangacolorizer/Utils$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/Utils;->v(Lb/b/c/g;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lb/b/c/g;


# direct methods
.method public constructor <init>(Lb/b/c/g;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/Utils$a;->b:Lb/b/c/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    new-instance v0, Lb/b/c/d$a;

    iget-object v1, p0, Ltech/maryandrew/mangacolorizer/Utils$a;->b:Lb/b/c/g;

    invoke-direct {v0, v1}, Lb/b/c/d$a;-><init>(Landroid/content/Context;)V

    const v1, 0x7f12002f

    invoke-virtual {v0, v1}, Lb/b/c/d$a;->e(I)Lb/b/c/d$a;

    .line 1
    iget-object v1, v0, Lb/b/c/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    iget-object v2, v1, Landroidx/appcompat/app/AlertController$b;->a:Landroid/content/Context;

    const v3, 0x7f1200dc

    invoke-virtual {v2, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    move-result-object v2

    iput-object v2, v1, Landroidx/appcompat/app/AlertController$b;->g:Ljava/lang/CharSequence;

    .line 2
    new-instance v1, Ltech/maryandrew/mangacolorizer/Utils$a$a;

    invoke-direct {v1, p0}, Ltech/maryandrew/mangacolorizer/Utils$a$a;-><init>(Ltech/maryandrew/mangacolorizer/Utils$a;)V

    const v2, 0x7f1200a6

    invoke-virtual {v0, v2, v1}, Lb/b/c/d$a;->c(ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/d$a;

    invoke-virtual {v0}, Lb/b/c/d$a;->a()Lb/b/c/d;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    return-void
.end method
